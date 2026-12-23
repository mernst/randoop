package randoop.reflection.omitinputs.p;

/** A class with a method that a test cannot call directly, because its return type is hidden. */
public class HChild extends HBase {
  @Override
  public HiddenType hidden() {
    return null;
  }

  @Override
  public String visible() {
    return null;
  }
}

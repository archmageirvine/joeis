package irvine.oeis.a032;

/**
 * A032151 Shifts left under "CGJ" (necklace, element, labeled) transform.
 * @author Sean A. Irvine
 */
public class A032151 extends A032138 {

  protected A032151(final int shift) {
    super(Distinct.ELEMENTS, shift);
  }

  /** Construct the sequence. */
  public A032151() {
    this(1);
  }
}

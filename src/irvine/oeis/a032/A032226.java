package irvine.oeis.a032;

/**
 * A032226 Shifts left under "DGJ" (bracelet, element, labeled) transform.
 * @author Sean A. Irvine
 */
public class A032226 extends A032213 {

  protected A032226(final int shift) {
    super(Distinct.ELEMENTS, shift);
  }

  /** Construct the sequence. */
  public A032226() {
    this(1);
  }
}

package irvine.oeis.a099;



/**
 * A099303 Greatest integer x such that x' = n, or 0 if there is no such x, where x' is the arithmetic derivative of x.
 * @author Gregory Morse
 */
public class A099303 extends A099302 {

  /**
   * Construct the sequence.
   * @param oddOnly restrict the targets to odd numbers
   * @param semiprimes include semiprime solutions
   */
  protected A099303(final boolean oddOnly, final boolean semiprimes) {
    super(2, oddOnly, semiprimes);
  }

  /** Construct the sequence. */
  public A099303() {
    super(2, false, true);
  }

  @Override
  protected long update(final long previous, final long x) {
    return Math.max(previous, x);
  }
}

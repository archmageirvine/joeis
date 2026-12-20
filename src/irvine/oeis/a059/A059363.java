package irvine.oeis.a059;

/**
 * A059363 Lexicographically earliest increasing sequence of positive integers such that A001222(a(i)+a(j)) = A001222(a(i)) + A001222(a(j)) for all 1&lt;=i&lt;j.
 * @author Sean A. Irvine
 */
public class A059363 extends A059391 {

  /** Construct the sequence. */
  public A059363() {
    super(1);
  }

  @Override
  protected int required(final int omega, final int previous) {
    return omega + previous;
  }
}

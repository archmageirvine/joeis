package irvine.oeis.a020;

/**
 * A020944 a(2n+1) = |a(2n) - a(2n-1)|, a(2n) = a(n) + a(n-1), a(0) = -1.
 * @author Sean A. Irvine
 */
public class A020944 extends A020951 {

  /** Construct the sequence. */
  public A020944() {
    // From a(3) = a(1), induction gives a(2n+1) = |a(n)| = a(n) for n >= 1.
    super(-1, 1);
  }
}

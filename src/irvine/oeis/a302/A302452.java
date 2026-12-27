package irvine.oeis.a302;

/**
 * A302452 a(n) = coefficient of x^(2*n-1) in the n-th iteration (n-fold self-composition) of e.g.f. sinh(x).
 * @author Gregory Morse
 */
public class A302452 extends A302355 {

  /** Construct the sequence. */
  public A302452() {
    super("sinh(x)", true);
  }
}

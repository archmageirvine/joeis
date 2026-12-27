package irvine.oeis.a302;

/**
 * A302453 a(n) = coefficient of x^(2*n-1) in the n-th iteration (n-fold self-composition) of e.g.f. tan(x).
 * @author Gregory Morse
 */
public class A302453 extends A302355 {

  /** Construct the sequence. */
  public A302453() {
    super("tan(x)", true);
  }
}

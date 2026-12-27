package irvine.oeis.a302;

/**
 * A302357 a(n) = coefficient of x^n in the n-th iteration (n-fold self-composition) of the g.f. of Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A302357 extends A302355 {

  /** Construct the sequence. */
  public A302357() {
    super("x/(1-x-x^2)", false);
  }
}

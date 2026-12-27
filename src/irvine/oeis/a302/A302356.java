package irvine.oeis.a302;

/**
 * A302356 a(n) = coefficient of x^n in the n-th iteration (n-fold self-composition) of the g.f. of squares (A000290).
 * @author Gregory Morse
 */
public class A302356 extends A302355 {

  /** Construct the sequence. */
  public A302356() {
    super("x*(1+x)/(1-x)^3", false);
  }
}

package irvine.oeis.a401;

/**
 * A401604 E.g.f. A(x) satisfies: A(x) = x * exp(A(x) + A(x^2) + A(x^3) + A(x^4) + ... ).
 * @author Gregory Morse
 */
public class A401604 extends A401563 {

  /** Construct the sequence. */
  public A401604() {
    super(false);
  }
}

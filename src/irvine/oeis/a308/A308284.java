package irvine.oeis.a308;



/**
 * A308284 G.f. A(x) satisfies: A(x) = (1 + x) * A(x^3)*A(x^5)*A(x^7)* ... *A(x^(2*k-1))* ...
 * @author Gregory Morse
 */
public class A308284 extends A308283 {

  /** Construct the sequence. */
  public A308284() {
    super(true);
  }
}

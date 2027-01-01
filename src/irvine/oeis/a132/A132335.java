package irvine.oeis.a132;



/**
 * A132335 G.f.: A(x) = (A_1)^3 where A_1 = 1/[1 - x*(A_2)^3], A_2 = 1/[1 - x^2*(A_3)^3], A_3 = 1/[1 - x^3*(A_4)^3], ... A_n = 1/[1 - x^n*(A_{n+1})^3] for n&gt;=1.
 * @author Gregory Morse
 */
public class A132335 extends A132332 {

  /** Construct the sequence. */
  public A132335() {
    super(3, 3);
  }
}

package irvine.oeis.a132;



/**
 * A132333 G.f.: A(x) = (A_1)^2 where A_1 = 1/[1 - x*(A_2)^2], A_2 = 1/[1 - x^2*(A_3)^2], A_3 = 1/[1 - x^3*(A_4)^2], ... A_n = 1/[1 - x^n*(A_{n+1})^2] for n&gt;=1.
 * @author Gregory Morse
 */
public class A132333 extends A132332 {

  /** Construct the sequence. */
  public A132333() {
    super(2, 2);
  }
}

package irvine.oeis.a137;



/**
 * A137984 G.f.: A(x) = 1/(1 - 2*x*[A_1(x)]^(1/2)); A_1(x) = 1/(1 - 4*x*[A_2(x)]^(1/4)); ...; where A_{n-1}(x) = 1/(1 - 2^n*x*[A_{n}(x)]^(1/2^n)) for n&gt;=1 with A_0(x)=A(x).
 * @author Gregory Morse
 */
public class A137984 extends A137983 {

  /** Construct the sequence. */
  public A137984() {
    super(1);
  }
}

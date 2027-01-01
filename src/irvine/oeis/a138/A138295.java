package irvine.oeis.a138;



/**
 * A138295 G.f.: A(x) = (1+x) + x*A_2(x)^2; A_2(x) = (1+x)^2 + x*A_3(x)^2; ...; A_{n}(x) = (1+x)^n + x*A_{n+1}(x)^2 for n&gt;=1 with A(x) = A_1(x).
 * @author Gregory Morse
 */
public class A138295 extends A138294 {

  /** Construct the sequence. */
  public A138295() {
    super(1);
  }
}

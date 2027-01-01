package irvine.oeis.a268;



/**
 * A268171 E.g.f. A(x) satisfies: A(x) = exp(1+x - exp(x)) * exp( Integral C(x) dx )  such that C(x) = exp( Integral A(x) dx ), where the constant of integration is zero.
 * @author Gregory Morse
 */
public class A268171 extends A268170 {

  /** Construct the sequence. */
  public A268171() {
    super(true);
  }
}

package irvine.oeis.a136;



/**
 * A136751 G.f.: A(x) = ...o x/(1-x^4) o x/(1-x^3) o x/(1-x^2) o x/(1-x), composition of functions x/(1-x^n) for n = 1,2,3,...
 * @author Gregory Morse
 */
public class A136751 extends A136750 {

  /** Construct the sequence. */
  public A136751() {
    super(0, true, false);
  }
}

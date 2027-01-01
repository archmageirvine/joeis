package irvine.oeis.a136;



/**
 * A136752 G.f.: A(x) = x/(1-x) o x/(1-x^2) o x/(1-x^4) o x/(1-x^8) o..., composition of functions x/(1 - x^{2^n}) for n=0,1,2,3,...
 * @author Gregory Morse
 */
public class A136752 extends A136750 {

  /** Construct the sequence. */
  public A136752() {
    super(0, false, true);
  }
}

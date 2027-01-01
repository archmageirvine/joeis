package irvine.oeis.a136;



/**
 * A136753 G.f.: A(x) = ...o x/(1-x^8) o x/(1-x^4) o x/(1-x^2) o x/(1-x), composition of functions x/(1 - x^{2^n}) for n=...,3,2,1,0.
 * @author Gregory Morse
 */
public class A136753 extends A136750 {

  /** Construct the sequence. */
  public A136753() {
    super(1, true, true);
  }
}

package irvine.oeis.a372;

/**
 * A372448 a(n) is the 2-adic valuation of 1 + 3*{the n-th iterate of 27 with A371094}.
 * @author Gregory Morse
 */
public class A372448 extends CollatzExpansion27 {

  /** Construct the sequence. */
  public A372448() {
    super(Mode.VALUATION);
  }
}

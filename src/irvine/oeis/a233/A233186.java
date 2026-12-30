package irvine.oeis.a233;

import irvine.oeis.a167.A167507;

/**
 * A233186 a(n) is the least number not smaller than the total number of letters in the French names for all terms up to and including a(n).
 * @author Gregory Morse
 */
public class A233186 extends A233184 {

  /** Construct the sequence. */
  public A233186() {
    super(A167507::letters, false);
  }
}

package irvine.oeis.a308;

import irvine.oeis.a010.A010060;
import irvine.oeis.a307.A307095;

/**
 * A308182 Let S_n = prefix of length n of Thue-Morse sequence A010060; let P = longest palindromic suffix of S_n; a(n) = length of P if P occurs just once as a factor of S_n, otherwise a(n) = 0.
 * @author Gregory Morse
 */
public class A308182 extends A307095 {

  /** Construct the sequence. */
  public A308182() {
    super(new A010060(), true);
  }
}

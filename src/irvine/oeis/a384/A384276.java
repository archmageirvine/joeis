package irvine.oeis.a384;

import irvine.oeis.a381.A381902;

/**
 * A384276 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest unused positive number that is coprime to a(n-1) while the total number of prime factors, counted with multiplicity, of the form 4*k+1 and 4*k+3 for all terms a(1)..a(n) never differs by more than 1.
 * @author Gregory Morse
 */
public class A384276 extends A381902 {

  /** Construct the sequence. */
  public A384276() {
    super(false);
  }
}

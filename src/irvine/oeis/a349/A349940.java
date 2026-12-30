package irvine.oeis.a349;

import irvine.oeis.FilterSequence;
import irvine.oeis.a339.A339863;

/**
 * A349940 Terms of A339863 that are congruent to 5 modulo 6: numbers k == 5 (mod 6) such that A005179(k-1) &gt; A005179(k) &lt; A005179(k+1) &gt;A005179(k+2) &lt; A005179(k+3).
 * @author Gregory Morse
 */
public class A349940 extends FilterSequence {

  /** Construct the sequence. */
  public A349940() {
    super(1, new A339863(), k -> k.mod(6) == 5);
  }
}

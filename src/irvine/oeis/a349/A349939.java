package irvine.oeis.a349;

import irvine.oeis.FilterSequence;
import irvine.oeis.a328.A328897;

/**
 * A349939 Terms in A328897 that are not divisible by 3: numbers k &gt; 1 not divisible by 2 or 3 such that A005179(k-1) &gt; A005179(k) &lt; A005179(k+1).
 * @author Gregory Morse
 */
public class A349939 extends FilterSequence {

  /** Construct the sequence. */
  public A349939() {
    super(1, new A328897(), k -> k.mod(3) != 0);
  }
}

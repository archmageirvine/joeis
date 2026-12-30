package irvine.oeis.a244;

import irvine.oeis.FilterPositionSequence;

/**
 * A244156 Numbers n such that when the n-th Catalan restricted growth string [b_k, b_{k-1}, ..., b_2, b_1] (see A239903) is viewed as a simple numeral in Catalan Base: b_k*C(k) + b_{k-1}*C(k-1) + ... + b_2*C(2) +b_1*C(1) it differs from n. Here C(m) = A000108(m).
 * @author Gregory Morse
 */
public class A244156 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A244156() {
    super(1, 0, new A244157(), k -> !k.isZero());
  }
}

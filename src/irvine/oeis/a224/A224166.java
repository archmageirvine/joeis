package irvine.oeis.a224;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A224166 Number of halving and tripling steps to reach the last number of the cycle in the Collatz (3x+1) problem for the negative integers (the initial term is counted).
 * @author Gregory Morse
 */
public class A224166 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A224166() {
    super(1, new A224183(), k -> k.add(1));
  }
}

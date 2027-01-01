package irvine.oeis.a247;

import irvine.math.function.Functions;
import irvine.oeis.a015.A015976;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A247123 Palindromes obtained after one iteration of Reverse and Add applied to the terms of A015976.
 * @author Gregory Morse
 */
public class A247123 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A247123() {
    super(2, new A015976(), v -> v.add(Functions.REVERSE.z(v)));
  }
}

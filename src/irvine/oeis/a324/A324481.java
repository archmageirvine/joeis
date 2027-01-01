package irvine.oeis.a324;

import irvine.oeis.InverseSequence;
import irvine.oeis.a274.A274641;

/**
 * A324481 Index of first occurrence of n in the spiral shown in A274641.
 * @author Gregory Morse
 */
public class A324481 extends InverseSequence {

  /** Construct the sequence. */
  public A324481() {
    super(0, 0, new A274641());
  }
}

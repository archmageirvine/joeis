package irvine.oeis.a255;

import irvine.oeis.transform.BlockLengthTransform;

/**
 * A255122 Simple self-inverse permutation of natural numbers: after zero, list each block of A255071(n) numbers in reverse order, from A255061(n+1) to A255062(n).
 * @author Gregory Morse
 */
public class A255122 extends BlockLengthTransform {

  /** Construct the sequence. */
  public A255122() {
    super(new A255071(), Mode.REVERSE);
  }
}

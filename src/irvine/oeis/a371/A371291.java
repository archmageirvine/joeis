package irvine.oeis.a371;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.base.BinaryIndexTransforms;

/**
 * A371291 Numbers whose binary indices are connected, where two numbers are connected iff they have a common factor.
 * @author Gregory Morse
 */
public class A371291 extends FilterSequence {

  /** Construct the sequence. */
  public A371291() {
    super(1, new A000027(), BinaryIndexTransforms::connected);
  }
}

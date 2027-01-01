package irvine.oeis.a109;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A109410 Prime numbers p such that p = digit sum of cubes in A109408.
 * @author Gregory Morse
 */
public class A109410 extends FilterSequence {

  /** Construct the sequence. */
  public A109410() {
    super(1, new SimpleTransformSequence(new A000027(), k -> Functions.DIGIT_SUM.z(k.pow(3))), PRIME);
  }
}

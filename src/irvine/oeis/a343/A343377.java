package irvine.oeis.a343;

import irvine.oeis.Combiner;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000009;

/**
 * A343377 Number of strict integer partitions of n with no part divisible by all the others.
 * @author Gregory Morse
 */
public class A343377 extends PrependSequence {

  /** Construct the sequence. */
  public A343377() {
    super(new Combiner(new A000009(), new A343347(), Combiner.SUBTRACT).skip(1), 1);
  }
}

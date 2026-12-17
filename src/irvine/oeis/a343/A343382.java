package irvine.oeis.a343;

import irvine.oeis.Combiner;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000009;

/**
 * A343382 Number of strict integer partitions of n with either (1) no part dividing all the others or (2) no part divisible by all the others.
 * @author Gregory Morse
 */
public class A343382 extends PrependSequence {

  /** Construct the sequence. */
  public A343382() {
    super(new Combiner(new A000009(), new A343378(), Combiner.SUBTRACT).skip(1), 1);
  }
}

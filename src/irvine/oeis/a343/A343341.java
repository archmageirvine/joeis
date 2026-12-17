package irvine.oeis.a343;

import irvine.oeis.Combiner;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000041;
import irvine.oeis.a130.A130689;

/**
 * A343341 Number of integer partitions of n with no part divisible by all the others.
 * @author Gregory Morse
 */
public class A343341 extends PrependSequence {

  /** Construct the sequence. */
  public A343341() {
    super(new Combiner(new A000041(), new A130689(), Combiner.SUBTRACT).skip(1), 1);
  }
}

package irvine.oeis.a114;

import irvine.oeis.InterleaveSequence;
import irvine.oeis.a001.A001653;
import irvine.oeis.a002.A002315;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A114336 Pythagorean triples of nearly isosceles triangle.
 * @author Gregory Morse
 */
public class A114336 extends InterleaveSequence {

  /** Construct the sequence. */
  public A114336() {
    super(1,
      new SimpleTransformSequence(new A002315().skip(), k -> k.subtract(1).divide2()),
      new SimpleTransformSequence(new A002315().skip(), k -> k.add(1).divide2()), new A001653().skip());
  }
}

package irvine.oeis.a168;

import irvine.math.z.Z;
import irvine.oeis.UnionSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A168363 Squares and cubes of primes.
 * @author Sean A. Irvine
 */
public class A168363 extends UnionSequence {

  /** Construct the sequence. */
  public A168363() {
    super(1, new SimpleTransformSequence(new A000040(), Z::square), new SimpleTransformSequence(new A000040(), p -> p.pow(3)));
  }
}

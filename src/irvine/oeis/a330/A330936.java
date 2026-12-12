package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.a001.A001055;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A330936 Number of nontrivial factorizations of n into factors &gt; 1.
 * @author Gregory Morse
 */
public class A330936 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A330936() {
    super(1, new A001055(), n -> n.subtract(2).max(Z.ZERO));
  }
}

package irvine.oeis.a255;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A255062 Number of steps to reach 0 when starting from (2^n)-1 and iterating the map x -&gt; x - (number of runs in binary representation of x): a(n) = A255072(A000225(n)).
 * @author Gregory Morse
 */
public class A255062 extends PrependSequence {

  /** Construct the sequence. */
  public A255062() {
    super(new SimpleTransformSequence(new A255061(), k -> k.add(1)), Z.ZERO);
  }
}

package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A292379 Odd numbers k such that A292270((k-1)/2) is a square &lt; ((k-1)/2)^2.
 * @author Gregory Morse
 */
public class A292379 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A292379() {
    super(new FilterPositionSequence(1, 0, new A292270(), (n, v) -> v.isSquare()
      && v.compareTo(Z.valueOf(n).square()) < 0), k -> k.multiply2().add(1));
  }
}

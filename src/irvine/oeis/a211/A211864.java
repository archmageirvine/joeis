package irvine.oeis.a211;

import irvine.math.z.Z;
import irvine.oeis.a000.A000244;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A211864 Powers of three read in base 2.
 * @author Gregory Morse
 */
public class A211864 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A211864() {
    super(0, new A000244(), n -> {
      Z res = Z.ZERO;
      for (final char c : n.toString().toCharArray()) {
        res = res.multiply2().add(c - '0');
      }
      return res;
    });
  }
}

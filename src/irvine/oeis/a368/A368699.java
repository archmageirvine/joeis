package irvine.oeis.a368;

import irvine.math.z.Z;
import irvine.oeis.a005.A005940;
import irvine.oeis.a344.A344005;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A368699 a(n) = A354989(A005940(1+n)).
 * @author Gregory Morse
 */
public class A368699 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A368699() {
    super(0, new A005940(), n -> {
      final Z m = A344005.leastIndex(n);
      return n.gcd(m).compareTo(n.gcd(m.add(1))) > 0 ? Z.ONE : Z.ZERO;
    });
  }
}

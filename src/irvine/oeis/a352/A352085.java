package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A352085 a(n) is the quotient wt(m^2) / wt(m), where wt = binary weight = A000120 and m = A352084(n).
 * @author Gregory Morse
 */
public class A352085 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A352085() {
    super(1, new A352084(), k -> Z.valueOf(k.square().bitCount() / k.bitCount()));
  }
}

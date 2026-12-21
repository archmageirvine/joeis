package irvine.oeis.a205;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a000.A000040;

/**
 * A205510 Binary Hamming distance between prime(n) and prime(n+1).
 * @author Gregory Morse
 */
public class A205510 extends Combiner {

  /** Construct the sequence. */
  public A205510() {
    super(1, new A000040(), new A000040().skip(), (p, q) -> Z.valueOf(p.xor(q).bitCount()));
  }
}

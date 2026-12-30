package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a090.A090418;

/**
 * A257318 Numbers n whose binary expansion can be written as the concatenation of the binary expansion of prime numbers in at least two different ways (not allowing leading zeros).
 * @author Gregory Morse
 */
public class A257318 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A257318() {
    super(1, 1, new A090418().skip(), v -> v.compareTo(Z.ONE) > 0);
  }
}

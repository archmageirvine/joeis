package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.a320.A320322;

/**
 * A322528 Number of integer partitions of n whose parts all have the same number of prime factors (counted with multiplicity) and whose product of parts is a power of a squarefree number (A072774).
 * @author Gregory Morse
 */
public class A322528 extends A320322 {

  /** Construct the sequence. */
  public A322528() {
    super(true, Z.ONE);
  }

  @Override
  protected boolean accept(final int[] powers) {
    int power = 0;
    for (final int e : powers) {
      if (e > 0) {
        if (power != 0 && power != e) {
          return false;
        }
        power = e;
      }
    }
    return true;
  }
}

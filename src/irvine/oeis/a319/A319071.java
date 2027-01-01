package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.a320.A320322;

/**
 * A319071 Number of integer partitions of n whose product of parts is a perfect power and whose parts all have the same number of prime factors, counted with multiplicity.
 * @author Gregory Morse
 */
public class A319071 extends A320322 {

  /** Construct the sequence. */
  public A319071() {
    super(true, Z.ONE);
  }
}

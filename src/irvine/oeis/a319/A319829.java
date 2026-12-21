package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.oeis.FermiDiracHeinzSequence;

/**
 * A319829 FDH numbers of strict integer partitions of odd numbers.
 * @author Gregory Morse
 */
public class A319829 extends FermiDiracHeinzSequence {

  /** Construct the sequence. */
  public A319829() {
    super(p -> Functions.SUM.z(p).isOdd());
  }
}

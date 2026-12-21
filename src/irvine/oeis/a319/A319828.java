package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.oeis.FermiDiracHeinzSequence;

/**
 * A319828 FDH numbers of strict integer partitions of even numbers.
 * @author Gregory Morse
 */
public class A319828 extends FermiDiracHeinzSequence {

  /** Construct the sequence. */
  public A319828() {
    super(p -> Functions.SUM.z(p).isEven());
  }
}

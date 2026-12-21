package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.oeis.FermiDiracHeinzSequence;

/**
 * A319827 FDH numbers of relatively prime strict integer partitions.
 * @author Gregory Morse
 */
public class A319827 extends FermiDiracHeinzSequence {

  /** Construct the sequence. */
  public A319827() {
    super(p -> p.length > 0 && Functions.GCD.i(p) == 1);
  }
}

package irvine.oeis.a383;

import irvine.oeis.recur.HolonomicRecurrence;

/**
 * A383372 Number of centrally symmetric Baxter permutations of length n.
 * @author Gregory Morse
 */
public class A383372 extends HolonomicRecurrence {

  /** Construct the sequence. */
  public A383372() {
    super(0, "[[0],"
      + "[-11520,9600,7056,-7144,952,360,-72],"
      + "[-1920,1568,-608,288,-96],"
      + "[-480,3248,-1266,-1951,1121,63,-63],"
      + "[-1200,-1012,58,276,-42],"
      + "[240,1340,384,-423,-137,27,9]]", "[1,1,2,2]");
  }
}

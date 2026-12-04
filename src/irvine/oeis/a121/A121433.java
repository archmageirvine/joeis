package irvine.oeis.a121;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.SubpartitionSequence;

/**
 * A121433 Number of subpartitions of partition P=[0,0,0,0,1,1,1,1,1,2,2,2,2,2,2,3,...], where P(n) = [(sqrt(8*n+49) - 7)/2].
 * - 7)/2].
 * @author Gregory Morse
 */
public class A121433 extends SubpartitionSequence {

  /** Construct the sequence. */
  public A121433() {
    super(n -> Z.valueOf((Functions.SQRT.l(8L * n + 49) - 7) / 2));
  }
}

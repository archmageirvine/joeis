package irvine.oeis.a121;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.SubpartitionSequence;

/**
 * A121430 Number of subpartitions of partition P=[0,1,1,2,2,2,3,3,3,3,4,...] (A003056).
 * @author Gregory Morse
 */
public class A121430 extends SubpartitionSequence {

  /** Construct the sequence. */
  public A121430() {
    super(n -> Z.valueOf((Functions.SQRT.l(8L * n + 1) - 1) / 2));
  }
}

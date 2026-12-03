package irvine.oeis.a121;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.SubpartitionSequence;

/**
 * A121431 Number of subpartitions of partition P=[0,0,1,1,1,2,2,2,2,3,3,3,3,3,4,...] (A052146).
 * @author Gregory Morse
 */
public class A121431 extends SubpartitionSequence {

  /** Construct the sequence. */
  public A121431() {
    super(n -> Z.valueOf((Functions.SQRT.l(8L * n + 9) - 3) / 2));
  }
}

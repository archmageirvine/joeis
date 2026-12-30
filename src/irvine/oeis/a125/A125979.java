package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a014.A014486;
import irvine.oeis.a057.A057164;

/**
 * A125979 Signature-permutation of a Catalan automorphism: composition of A125976 and A057164.
 * @author Gregory Morse
 */
public class A125979 extends A014486 {

  @Override
  public Z next() {
    return Functions.GLOBAL_CATALAN_RANK.z(A125974.transform(A057164.bcr(super.next())));
  }
}

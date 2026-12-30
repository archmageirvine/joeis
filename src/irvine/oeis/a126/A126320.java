package irvine.oeis.a126;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a014.A014486;
import irvine.oeis.a057.A057162;
import irvine.oeis.a057.A057164;

/**
 * A126320 Signature-permutation of a self-inverse Catalan automorphism: A057163 conjugated by A057164.
 * @author Gregory Morse
 */
public class A126320 extends A014486 {

  @Override
  public Z next() {
    return Functions.GLOBAL_CATALAN_RANK.z(A057164.bcr(A057162.reflectBinTree(A057164.bcr(super.next()))));
  }
}

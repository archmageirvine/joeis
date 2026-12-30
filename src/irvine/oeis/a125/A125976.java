package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a014.A014486;

/**
 * A125976 Signature-permutation of Kreweras' 1970 involution on Dyck paths.
 * @author Gregory Morse
 */
public class A125976 extends A014486 {

  @Override
  public Z next() {
    return Functions.GLOBAL_CATALAN_RANK.z(A125974.transform(super.next()));
  }
}

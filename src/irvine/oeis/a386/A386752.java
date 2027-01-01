package irvine.oeis.a386;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A386752 Decimal expansion of the volume of a disphenocingulum with unit edges.
 * @author Gregory Morse
 */
public class A386752 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A386752() {
    super(1, Polynomial.create(
      new Z("479556973248657693884401"),
      Z.ZERO,
      new Z("-3212114716816853362953264"),
      Z.ZERO,
      new Z("-5891096640600351061013664"),
      Z.ZERO,
      new Z("48042947402464500749392128"),
      Z.ZERO,
      new Z("14389309497459555704164608"),
      Z.ZERO,
      new Z("-63327534106871321714442240"),
      Z.ZERO,
      new Z("246234688242991598853881856"),
      Z.ZERO,
      new Z("-133907540390420673677230080"),
      Z.ZERO,
      new Z("20902529024429842816303104"),
      Z.ZERO,
      new Z("-4133410366404688544268288"),
      Z.ZERO,
      new Z("-796837093078664749252608"),
      Z.ZERO,
      new Z("54451372392730545094656"),
      Z.ZERO,
      new Z("1213025622610333925376")), CR.valueOf(3.75), CR.valueOf(3.875));
  }
}

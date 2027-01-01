package irvine.oeis.a219;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A219245 Decimal expansion of the maximum M(4) of the ratio (Sum_{k=1..4} (x(1)*x(2)*...*x(k))^(1/k))/(x(1) + ... + x(4)) taken over x(1), ..., x(4) &gt; 0.
 * @author Gregory Morse
 */
public class A219245 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A219245() {
    super(1, Polynomial.create(
      Z.valueOf(387420489),
      Z.valueOf(22039921152L),
      Z.valueOf(373658292864L),
      Z.valueOf(12841816536576L),
      Z.valueOf(274965186525696L),
      Z.valueOf(-201976270848000L),
      Z.valueOf(42624005978423296L),
      Z.valueOf(342213608420278272L),
      Z.valueOf(660475521813381120L),
      Z.valueOf(-2629784260986273792L),
      new Z("41447678188009291776"),
      new Z("427447433656163893248"),
      new Z("-198705178996352483328"),
      new Z("-2098418839125516877824"),
      new Z("16905530303693690241024"),
      new Z("14417509185682352898048"),
      new Z("-20033038006659651207168"),
      new Z("-149735761790067869220864"),
      new Z("18738444188050884919296"),
      new Z("361130725214496730644480"),
      new Z("220843507713085418766336"),
      new Z("-1387347813563214701002752"),
      new Z("1472163837099830446915584"),
      new Z("-654295038711035754184704"),
      new Z("109049173118505959030784")), CR.valueOf(1.40625), CR.valueOf(1.4375));
  }
}
